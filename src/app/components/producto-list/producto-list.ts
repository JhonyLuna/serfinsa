import { Component, OnInit, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatChipsModule } from '@angular/material/chips';
import { MatSnackBarModule, MatSnackBar } from '@angular/material/snack-bar';
import { MatDialogModule, MatDialog, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { FormsModule } from '@angular/forms';

import { ProductoService } from '../../services/producto.service';
import { AuthService } from '../../services/auth.service';
import { Producto, ProductType } from '../../models/producto.model';

@Component({
  selector: 'app-producto-list',
  standalone: true,
  imports: [
    CommonModule, 
    MatTableModule, 
    MatButtonModule, 
    MatIconModule, 
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatChipsModule,
    MatSnackBarModule,
    MatDialogModule,
    MatProgressSpinnerModule,
    FormsModule
  ],
  templateUrl: './producto-list.html',
  styleUrls: ['./producto-list.css']
})
export class ProductoListComponent implements OnInit {
  productos: Producto[] = [];
  productTypes: ProductType[] = [];
  displayedColumns: string[] = ['name', 'description', 'price', 'stock', 'productTypeName', 'createdByFullName', 'actions'];
  isLoading: boolean = false;
  searchTerm: string = '';
  selectedProductType: number | null = null;
  currentUser: any = null;

  constructor(
    private productoService: ProductoService,
    private authService: AuthService,
    private router: Router,
    private snackBar: MatSnackBar,
    private dialog: MatDialog
  ) {}

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    this.cargarProductos();
    this.cargarTiposProducto();
  }

  cargarProductos(): void {
    this.isLoading = true;
    this.productoService.getAll(undefined, this.searchTerm, this.selectedProductType || undefined)
      .subscribe({
        next: (data) => {
          this.productos = data;
          this.isLoading = false;
        },
        error: (error) => {
          console.error('Error al cargar productos:', error);
          this.snackBar.open('Error al cargar productos', 'Cerrar', { duration: 3000 });
          this.isLoading = false;
        }
      });
  }

  cargarTiposProducto(): void {
    this.productoService.getProductTypes().subscribe({
      next: (data) => this.productTypes = data,
      error: (error) => console.error('Error al cargar tipos de producto:', error)
    });
  }

  eliminar(id?: number): void {
    if (id) {
      const dialogRef = this.dialog.open(ConfirmDialogComponent, {
        width: '400px',
        data: { message: '¿Estás seguro de que deseas eliminar este producto?' }
      });

      dialogRef.afterClosed().subscribe(result => {
        if (result) {
          this.productoService.delete(id).subscribe({
            next: () => {
              this.snackBar.open('Producto eliminado exitosamente', 'Cerrar', { duration: 3000 });
              this.cargarProductos();
            },
            error: (error) => {
              console.error('Error al eliminar producto:', error);
              this.snackBar.open('Error al eliminar producto', 'Cerrar', { duration: 3000 });
            }
          });
        }
      });
    }
  }

  editar(id?: number): void {
    this.router.navigate(['/products/edit', id]);
  }

  nuevo(): void {
    this.router.navigate(['/products/new']);
  }

  buscar(): void {
    this.cargarProductos();
  }

  limpiarFiltros(): void {
    this.searchTerm = '';
    this.selectedProductType = null;
    this.cargarProductos();
  }

  logout(): void {
    this.authService.logout().subscribe({
      next: () => {
        this.router.navigate(['/login']);
      },
      error: (error) => {
        console.error('Error al cerrar sesión:', error);
        this.router.navigate(['/login']);
      }
    });
  }

  canEdit(producto: Producto): boolean {
    if (!this.currentUser) return false;
    return this.authService.isAdmin() || producto.createdById === this.currentUser.id;
  }

  canDelete(producto: Producto): boolean {
    return this.canEdit(producto);
  }
}

@Component({
  selector: 'app-confirm-dialog',
  template: `
    <h2 mat-dialog-title>Confirmar</h2>
    <mat-dialog-content>{{ data.message }}</mat-dialog-content>
    <mat-dialog-actions align="end">
      <button mat-button mat-dialog-close>Cancelar</button>
      <button mat-button [mat-dialog-close]="true" color="warn">Eliminar</button>
    </mat-dialog-actions>
  `,
  standalone: true,
  imports: [MatDialogModule, MatButtonModule]
})
export class ConfirmDialogComponent {
  constructor(@Inject(MAT_DIALOG_DATA) public data: any) {}
}
