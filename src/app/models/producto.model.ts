export interface Producto {
  id?: number;
  name: string;
  description: string;
  price: number;
  stock: number;
  productTypeId?: number;
  productTypeName?: string;
  createdById?: number;
  createdByFullName?: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface ProductType {
  id: number;
  name: string;
  description: string;
  createdAt: string;
  updatedAt: string;
}

export interface MessageDTO {
  message: string;
}
