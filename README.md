# Linear and Integer Programming Solver

A JavaFX desktop application for solving linear programming and integer programming problems using the Simplex Method,
Big M Method, and Gomory Cutting Plane Method.

The application was developed as an educational project to demonstrate how mathematical programming algorithms work and how their intermediate calculations can be presented through a graphical user interface.

## Features

- [x] Dynamic input for the number of variables and constraints
- [x] Linear objective function configuration
- [x] Support for **minimization** and **maximization**
- [x] Support for `≤` and `≥` constraints
- [x] Automatic conversion of inequalities into equations
- [x] Slack variable generation
- [x] Artificial variable generation
- [x] Big M Method for handling artificial variables
- [x] Simplex Method implementation
- [x] Step-by-step simplex tableau visualization
- [x] Pivot column, pivot row, and pivot element visualization
- [x] Exact rational arithmetic using a custom `Rat` class
- [x] Automatic verification of integer solutions
- [x] Gomory Cutting Plane Method for non-integer solutions
- [x] Step-by-step visualization of Gomory iterations
- [x] Display of the final optimal solution

---

## Algorithms

### Simplex Method
The Simplex Method is used to find an optimal solution to a linear programming problem.

### Big M Method
The Big M Method is used when artificial variables are required to construct an initial feasible basis.
The objective function is modified by introducing coefficients containing `M`.
The application then uses the Simplex Method to eliminate artificial variables and find a feasible optimal solution.

### Gomory Cutting Plane Method
The Gomory Method is used when the optimal solution of the linear programming relaxation contains fractional values but an integer solution is required.
