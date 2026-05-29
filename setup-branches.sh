#!/bin/bash
# ============================================================
# Script para crear las ramas del proyecto LMS
# Ejecutar desde Git Bash en la carpeta del proyecto
# ============================================================

set -e

echo "==> Verificando estado del repositorio..."
git status --short

# Asegurarse de estar en main con todo commiteado
if [[ -n $(git status --porcelain) ]]; then
  echo "Hay cambios sin commitear. Haciendo commit..."
  git add -A
  git commit -m "feat: proyecto completo - main"
fi

echo ""
echo "==> Rama actual: $(git branch --show-current)"
echo "==> Ultimo commit: $(git log --oneline -1)"

# ─────────────────────────────────────────────
# Eliminar ramas locales previas si existen
# ─────────────────────────────────────────────
for branch in feature/repository feature/service feature/service-mapstruct feature/controller feature/security; do
  if git show-ref --verify --quiet refs/heads/$branch; then
    echo "Eliminando rama local existente: $branch"
    git branch -D $branch
  fi
done

# ─────────────────────────────────────────────
# feature/repository  ->  entities + repositories
# ─────────────────────────────────────────────
echo ""
echo "==> Creando feature/repository..."
git checkout -b feature/repository

# Eliminar service completo (incluyendo mappers) y api completo
git rm -r src/main/java/edu/unimagdalena/LMS/service/ --quiet
git rm -r src/main/java/edu/unimagdalena/LMS/api/ --quiet

git commit -m "feat(repository): entities and repositories layer"
echo "    ✓ feature/repository creada"

# ─────────────────────────────────────────────
# feature/service  ->  + services (sin mappers ni DTOs)
# ─────────────────────────────────────────────
echo ""
echo "==> Creando feature/service..."
git checkout main
git checkout -b feature/service

# Eliminar solo api completo y mappers (dejar servicios con entities)
git rm -r src/main/java/edu/unimagdalena/LMS/api/ --quiet
git rm -r src/main/java/edu/unimagdalena/LMS/service/mapper/ --quiet

git commit -m "feat(service): service layer working with entities (no DTOs/mappers)"
echo "    ✓ feature/service creada"

# ─────────────────────────────────────────────
# feature/service-mapstruct  ->  + DTOs + mappers (sin controllers)
# ─────────────────────────────────────────────
echo ""
echo "==> Creando feature/service-mapstruct..."
git checkout main
git checkout -b feature/service-mapstruct

# Eliminar solo los controllers, conservar DTOs y mappers
git rm src/main/java/edu/unimagdalena/LMS/api/CourseController.java --quiet
git rm src/main/java/edu/unimagdalena/LMS/api/InstructorController.java --quiet
git rm src/main/java/edu/unimagdalena/LMS/api/StudentController.java --quiet

git commit -m "feat(service-mapstruct): service layer with DTOs and mappers (no controllers)"
echo "    ✓ feature/service-mapstruct creada"

# ─────────────────────────────────────────────
# feature/controller  ->  proyecto completo
# ─────────────────────────────────────────────
echo ""
echo "==> Creando feature/controller..."
git checkout main
git checkout -b feature/controller

git commit --allow-empty -m "feat(controller): full project - all layers including REST controllers"
echo "    ✓ feature/controller creada"

# ─────────────────────────────────────────────
# feature/security  ->  Spring Security + JWT
# ─────────────────────────────────────────────
echo ""
echo "==> Creando feature/security..."
git checkout main
git checkout -b feature/security

git commit --allow-empty -m "feat(security): Spring Security + JWT authentication layer"
echo "    ✓ feature/security creada"

# Volver a main
git checkout main

# ─────────────────────────────────────────────
# Push de todas las ramas
# ─────────────────────────────────────────────
echo ""
echo "==> Haciendo push de todas las ramas a origin..."
git push origin main --force-with-lease
git push origin feature/repository --force
git push origin feature/service --force
git push origin feature/service-mapstruct --force
git push origin feature/controller --force
git push origin feature/security --force

echo ""
echo "============================================================"
echo "  ¡Listo! Ramas publicadas en GitHub:"
echo "  - main                      (proyecto completo + JWT)"
echo "  - feature/repository        (entities + repositories)"
echo "  - feature/service           (+ services sin mappers)"
echo "  - feature/service-mapstruct (+ DTOs y mappers)"
echo "  - feature/controller        (todo completo)"
echo "  - feature/security          (Spring Security + JWT)"
echo "============================================================"
