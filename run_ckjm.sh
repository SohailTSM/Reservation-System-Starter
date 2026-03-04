#!/bin/bash

# Run CKJM metrics on Flight Reservation System
# Output: oo_metrics_before.txt

cd "/home/sohailtsm/M Tech Contents/SEM II/SE/Activities/Take Home Activity 2/Reservation-System-Starter"

echo "=== Flight Reservation System - Object-Oriented Metrics (BEFORE) ===" > oo_metrics_before.txt
echo "Generated: $(date)" >> oo_metrics_before.txt
echo "" >> oo_metrics_before.txt
echo "Columns: Class WMC DIT NOC CBO RFC LCOM Ca Ce NPM LCOM3 LOC DAM MFA MOA NOM IC CBM AMC CC CAM" >> oo_metrics_before.txt
echo "----------------------------------------" >> oo_metrics_before.txt

# CKJM needs both the jar and target/classes in classpath to resolve dependencies
# Run metrics on all compiled classes
java -cp "ckjm.jar:target/classes" gr.spinellis.ckjm.MetricsFilter \
    $(find target/classes -name "*.class" -type f) \
    2>/dev/null >> oo_metrics_before.txt

echo "" >> oo_metrics_before.txt
echo "=== Metric Definitions ===" >> oo_metrics_before.txt
echo "WMC  - Weighted Methods per Class" >> oo_metrics_before.txt
echo "DIT  - Depth of Inheritance Tree" >> oo_metrics_before.txt
echo "NOC  - Number of Children" >> oo_metrics_before.txt
echo "CBO  - Coupling Between Objects" >> oo_metrics_before.txt
echo "RFC  - Response For a Class" >> oo_metrics_before.txt
echo "LCOM - Lack of Cohesion in Methods" >> oo_metrics_before.txt
echo "Ca   - Afferent Coupling" >> oo_metrics_before.txt
echo "Ce   - Efferent Coupling" >> oo_metrics_before.txt
echo "NPM  - Number of Public Methods" >> oo_metrics_before.txt
echo "LOC  - Lines of Code" >> oo_metrics_before.txt
echo "DAM  - Data Access Metric" >> oo_metrics_before.txt
echo "MFA  - Measure of Functional Abstraction" >> oo_metrics_before.txt
echo "MOA  - Measure of Aggregation" >> oo_metrics_before.txt
echo "NOM  - Number of Methods" >> oo_metrics_before.txt
echo "IC   - Inheritance Coupling" >> oo_metrics_before.txt
echo "CBM  - Coupling Between Methods" >> oo_metrics_before.txt
echo "AMC  - Average Method Complexity" >> oo_metrics_before.txt
echo "CC   - McCabe Cyclomatic Complexity" >> oo_metrics_before.txt
echo "CAM  - Cohesion Among Methods" >> oo_metrics_before.txt

cat oo_metrics_before.txt
