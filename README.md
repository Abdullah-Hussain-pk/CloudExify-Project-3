# Employee Management System

Java Month 2 — Project 3 (CloudExify Summer Internship 2026)

## Concepts covered
- Inheritance (`Employee` → `Manager`, `Developer`, `HR`)
- Polymorphism (each subclass overrides `calculateSalary()`; `displayInfo()` overridden in `Manager`/`Developer`/`HR` and calls `super.displayInfo()`)
- Abstraction (`Employee` is `abstract`, `calculateSalary()` is an abstract method)
- Exception handling (`addEmployee` throws/catches `IllegalArgumentException` for non-positive salaries)
- `ArrayList<Employee>` + `Collections.sort` with a `Comparator`

## Files
| File | Purpose |
|---|---|
| `Employee.java` | Abstract parent class — shared fields, `displayInfo()`, abstract `calculateSalary()` |
| `Manager.java` | Salary = base + flat bonus |
| `Developer.java` | Salary = base + 20% bonus (5+ yrs experience) or 10% bonus (<5 yrs) |
| `HR.java` | Salary = base + 5% bonus on base salary |
| `EmployeeApp.java` | Driver class — `ArrayList`, validation, formatted table, sort-by-salary |

## How to run
```bash
cd src
javac *.java
java EmployeeApp
```

## Testing checklist (all verified)
- [x] Add Manager with bonus → salary = base + bonus
- [x] Add Developer with 5+ years → salary = base + 20% bonus
- [x] Add Developer with <5 years → salary = base + 10% bonus
- [x] Add HR → salary = base + 5% bonus
- [x] Display all employees → formatted table
- [x] Sort by salary → ascending order
- [x] Add employee with negative salary → error caught, not added
- [x] Calculate different types → polymorphism confirmed via `displayInfo()` and `calculateSalary()`

## Sample output
```
=== Adding Employees ===
Employee added: Ahmed
Employee added: Ali
Employee added: Sara
Employee added: Bilal

=== Testing Exception Handling ===
Error: Salary must be positive!

ID     Name            Salary
-----------------------------------
M001   Ahmed           60,000
D001   Ali             48,000
D002   Sara            38,500
H001   Bilal           31,500

=== Sorting ===
Sorted by salary!

ID     Name            Salary
-----------------------------------
H001   Bilal           31,500
D002   Sara            38,500
D001   Ali             48,000
M001   Ahmed           60,000
```
