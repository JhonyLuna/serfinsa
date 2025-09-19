import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Producto, ProductType, MessageDTO } from '../models/producto.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ProductoService {
  private apiUrl = `${environment.apiUrl}/api/products`;
  private productTypesUrl = `${environment.apiUrl}/api/product-types`;

  constructor(private http: HttpClient) {}

  getAll(id?: number, name?: string, productTypeId?: number): Observable<Producto[]> {
    let params = new HttpParams();
    if (id) params = params.set('id', id.toString());
    if (name) params = params.set('name', name);
    if (productTypeId) params = params.set('productTypeId', productTypeId.toString());
    
    return this.http.get<Producto[]>(this.apiUrl, { params });
  }

  getById(id: number): Observable<Producto> {
    return this.http.get<Producto>(`${this.apiUrl}/${id}`);
  }

  create(producto: Producto): Observable<Producto> {
    return this.http.post<Producto>(this.apiUrl, producto);
  }

  update(producto: Producto): Observable<Producto> {
    return this.http.put<Producto>(this.apiUrl, producto);
  }

  delete(id: number): Observable<MessageDTO> {
    return this.http.delete<MessageDTO>(`${this.apiUrl}/${id}`);
  }

  getProductTypes(): Observable<ProductType[]> {
    return this.http.get<ProductType[]>(this.productTypesUrl);
  }

  getProductsByType(productTypeId: number): Observable<Producto[]> {
    return this.http.get<Producto[]>(`${this.apiUrl}?productTypeId=${productTypeId}`);
  }
}
