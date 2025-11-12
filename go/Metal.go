package main

import "fmt"

type Metal struct {
	tipe         string
	density      float64
	conductivity float64
	temperature  float64
	meltingPoint string
	Solid
}

func (m *Metal) description() {
	fmt.Println("colot", m.color, "the metal", m.tipe, ",have a density: ", m.density, "have condutivity of", m.conductivity, "and meltilg point of", m.meltingPoint)
}
func (m Metal) getState() string {
	if m.temperature > 0 {
		return "the metal is hot "
	} else {
		return "the metal is no hot"
	}
}
func (m Metal) electry(conductivityActual float64) {
	if conductivityActual > m.conductivity {
		fmt.Println("the metal is electric ", conductivityActual)
	} else {
		fmt.Println("the metal is electric but normal", m.conductivity)

	}

}
func (m Metal) funding(temperatureCurrent float32) bool {

	if m.density > 26000 {
		fmt.Println("the oven is on")
		return true
	} else {
		return false
	}

}
