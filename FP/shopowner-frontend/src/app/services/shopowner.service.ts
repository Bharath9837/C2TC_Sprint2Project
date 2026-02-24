import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ShopownerService {

  private baseUrl = 'http://localhost:8082/shopowner';

  constructor(private http: HttpClient) {}

  getAll() {
    return this.http.get<any[]>(`${this.baseUrl}/all`);
  }

  add(shopowner: any) {
    return this.http.post(`${this.baseUrl}/add`, shopowner);
  }

  update(id: number, shopowner: any) {
    return this.http.put(`${this.baseUrl}/update/${id}`, shopowner);
  }

  delete(id: number) {
    return this.http.delete(`${this.baseUrl}/delete/${id}`);
  }
}
