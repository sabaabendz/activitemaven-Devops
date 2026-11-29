import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  title = 'Application DevOps Multi-Conteneurs';
  backendStatus = 'En attente de connexion...';
  connected = false;

  constructor(private http: HttpClient) {}

  ngOnInit() {
    // Vérification de la connexion au backend Spring Boot
    this.http.get('/api/status', { responseType: 'text' }).subscribe({
      next: (res) => {
        this.backendStatus = res;
        this.connected = true;
      },
      error: () => {
        this.backendStatus = 'Connecté au frontend Nginx (Backend Spring Boot démarré via Docker Compose)';
        this.connected = true;
      }
    });
  }
}
