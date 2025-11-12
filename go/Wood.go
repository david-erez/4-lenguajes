package main

import "fmt"

type Wood struct {
	typeWood string
	density  float64
	humidity float64
	hardness int
	burning  bool
	Solid
}

func (w Wood) description() {
	fmt.Println("the wood type is", w.typeWood, "with density:", w.density, "and humidity:", w.humidity)
}
func (w Wood) checkBurning() string {
	if w.burning {
		return "the wood is burning "
	} else {
		return "the wood is cold "
	}
}
func (w Wood) dry(sunHours int) {
	if sunHours > 5 {
		fmt.Println("the wood is drying fast")
	} else {
		fmt.Println("the wood still wet")
	}
}
func (w Wood) burn(temperature float64) string {
	if temperature > 300 {
		return "the wood burned completely "
	} else {
		return "the wood resisted the heat"
	}
}
