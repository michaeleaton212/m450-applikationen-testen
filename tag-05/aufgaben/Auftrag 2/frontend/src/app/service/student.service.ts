import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Student } from '../model/student';
import {Observable} from "rxjs";

@Injectable()
export class StudentService {

  private readonly studentUrl = '/api/students';

  constructor(private http: HttpClient) {}

  public findAll(): Observable<Student[]> {
    return this.http.get<Student[]>(this.studentUrl);
  }

  public save(student: Student) {
    return this.http.post<Student>(this.studentUrl, student);
  }
}
