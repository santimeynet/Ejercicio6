package com.example.controller;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/turnos")
public class TurnoController {
@GetMapping public String listar(){ return "turnos"; }
@PostMapping @PreAuthorize("hasRole('PACIENTE')")
public String crear(){ return "creado"; }
@DeleteMapping("/{id}")
@PreAuthorize("hasRole('ADMIN') or @turnoSecurity.esMedicoAsignado(#id, authentication.name)")
public String borrar(@PathVariable Long id){ return "eliminado"; }
}