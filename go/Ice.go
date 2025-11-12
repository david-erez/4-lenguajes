package main

import "fmt"

type Ice struct {
	temperature float64
	purity      string
	volume      int
	hardness    float64
	isFrozen    bool
	Solid
}

func (i Ice) description() {
	fmt.Println("the ice has purity of", i.purity, "temperature:", i.temperature, " and volume:", i.volume)
}
func (i Ice) checkState() string {
	if i.isFrozen {
		return "the ice is frozen "
	} else {
		return "the ice is hot"
	}
}
func (i Ice) coolDown(temp float64) {
	if temp < i.temperature {
		fmt.Println("the ice temperature is lower:", temp)
	} else {
		fmt.Println("the ice keeps same temperature:", i.temperature)
	}
}

func (i Ice) melt(temp float64) string {
	if temp > 0 {
		return "the ice melted "
	} else {
		return "still frozen "
	}
}
