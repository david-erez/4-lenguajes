package main

import "fmt"

type Rock struct {
	nameRock    string
	size        int
	composition string
	hard        bool
	handling    float64
	Solid
}

func (r Rock) description() {
	fmt.Println("the rock", r.nameRock, "is gigant:", r.size, "have composition of", r.composition, "and handling of", r.handling)
}
func (r Rock) isHard() string {
	if r.hard {
		return "the rock is hard "
	} else {
		return "the rock is soft"
	}
}
func (r Rock) handle(force float64) {
	if force > r.handling {
		fmt.Println("the rock broke whit", force)
	} else {
		fmt.Println("the rock resist with handling:", r.handling)
	}
}
func (r Rock) smash(sizeImpact int) bool {
	if sizeImpact > r.size {
		fmt.Println("the rock is destroyed")
		return true
	} else {
		fmt.Println("the rock resiste")
		return false
	}
}
