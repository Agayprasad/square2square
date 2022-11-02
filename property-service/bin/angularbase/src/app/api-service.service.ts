import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ApiServiceService {

  constructor(private httpClient: HttpClient) { }

  getProperties(){
    return this.httpClient.get<any>('http://localhost:9091/api/v2/findAll')
  }

  makePayment(payment: any){
    return this.httpClient.post<any>(`http://localhost:9090/api/v5`, payment, { responseType: 'json' })
  }

  updatePayment(id: string, status: string){
    return this.httpClient.put<any>(`http://localhost:9090/api/v5/${id}/${status}`, '')
  }
}
