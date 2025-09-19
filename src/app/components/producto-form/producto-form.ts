import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';

// Angular Material
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBarModule, MatSnackBar } from '@angular/material/snack-bar';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';

import { ProductoService } from '../../services/producto.service';
import { AuthService } from '../../services/auth.service';
import { Producto, ProductType } from '../../models/producto.model';

@Component({
  selector: 'app-producto-form',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule,
    MatIconModule,
    MatSnackBarModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './producto-form.html',
  styleUrls: ['./producto-form.css']
})
export class ProductoFormComponent implements OnInit {
  productoForm!: FormGroup;
  productoId?: number;
  titulo = 'Nuevo Producto';
  productTypes: ProductType[] = [];
  isLoading: boolean = false;
  isEditMode: boolean = false;

  constructor(
    private fb: FormBuilder,
    private productoService: ProductoService,
    private authService: AuthService,
    private route: ActivatedRoute,
    private router: Router,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.productoForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(3)]],
      description: [''],
      price: [0, [Validators.required, Validators.min(0.01)]],
      stock: [0, [Validators.required, Validators.min(0)]],
      productTypeId: [null]
    });

    this.productoId = Number(this.route.snapshot.paramMap.get('id'));
    this.isEditMode = !!this.productoId;

    if (this.isEditMode) {
      this.titulo = 'Editar Producto';
      this.cargarProducto();
    }

    this.cargarTiposProducto();
  }

  cargarProducto(): void {
    if (this.productoId) {
      this.isLoading = true;
      this.productoService.getById(this.productoId).subscribe({
        next: (producto) => {
          this.productoForm.patchValue({
            name: producto.name,
            description: producto.description,
            price: producto.price,
            stock: producto.stock,
            productTypeId: producto.productTypeId
          });
          this.isLoading = false;
        },
        error: (error) => {
          console.error('Error al cargar producto:', error);
          this.snackBar.open('Error al cargar el producto', 'Cerrar', { duration: 3000 });
          this.router.navigate(['/products']);
          this.isLoading = false;
        }
      });
    }
  }

  cargarTiposProducto(): void {
    this.productoService.getProductTypes().subscribe({
      next: (types) => this.productTypes = types,
      error: (error) => console.error('Error al cargar tipos de producto:', error)
    });
  }

  guardar(): void {
    if (this.productoForm.invalid) {
      this.markFormGroupTouched();
      return;
    }

    this.isLoading = true;
    const productoData = this.productoForm.value;

    if (this.isEditMode) {
      this.actualizarProducto(productoData);
    } else {
      this.crearProducto(productoData);
    }
  }

  crearProducto(productoData: any): void {
    this.productoService.create(productoData).subscribe({
      next: (producto) => {
        this.snackBar.open('Producto creado exitosamente', 'Cerrar', { duration: 3000 });
        this.router.navigate(['/products']);
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error al crear producto:', error);
        this.snackBar.open('Error al crear el producto', 'Cerrar', { duration: 3000 });
        this.isLoading = false;
      }
    });
  }

  actualizarProducto(productoData: any): void {
    if (this.productoId) {
      const updateData = { ...productoData, id: this.productoId };
      this.productoService.update(updateData).subscribe({
        next: (producto) => {
          this.snackBar.open('Producto actualizado exitosamente', 'Cerrar', { duration: 3000 });
          this.router.navigate(['/products']);
          this.isLoading = false;
        },
        error: (error) => {
          console.error('Error al actualizar producto:', error);
          this.snackBar.open('Error al actualizar el producto', 'Cerrar', { duration: 3000 });
          this.isLoading = false;
        }
      });
    }
  }

  cancelar(): void {
    this.router.navigate(['/products']);
  }

  private markFormGroupTouched(): void {
    Object.keys(this.productoForm.controls).forEach(key => {
      const control = this.productoForm.get(key);
      control?.markAsTouched();
    });
  }

  getErrorMessage(fieldName: string): string {
    const control = this.productoForm.get(fieldName);
    if (control?.hasError('required')) {
      return `${this.getFieldLabel(fieldName)} es obligatorio`;
    }
    if (control?.hasError('minlength')) {
      return `${this.getFieldLabel(fieldName)} debe tener al menos 3 caracteres`;
    }
    if (control?.hasError('min')) {
      return `${this.getFieldLabel(fieldName)} debe ser mayor a 0`;
    }
    return '';
  }

  private getFieldLabel(fieldName: string): string {
    const labels: { [key: string]: string } = {
      'name': 'Nombre',
      'description': 'Descripción',
      'price': 'Precio',
      'stock': 'Stock'
    };
    return labels[fieldName] || fieldName;
  }

  isFieldInvalid(fieldName: string): boolean {
    const control = this.productoForm.get(fieldName);
    return !!(control && control.invalid && (control.dirty || control.touched));
  }
}
