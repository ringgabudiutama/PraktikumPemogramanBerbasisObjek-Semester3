#!/bin/bash
mkdir -p out && javac -d out src/id/ac/polinema/*.java && java -cp out id.ac.polinema.Main
