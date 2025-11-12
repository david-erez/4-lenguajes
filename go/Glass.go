package main

import "fmt"

type Glass struct {
	transparecy string
	durabiliy   string
	whit        int
	high        int
	functional  bool
	Solid
}

func (g Glass) description() {
	fmt.Println("the glass has transparency of", g.transparecy, "and durability:", g.durabiliy, "with width", g.whit, "and height", g.high)

}

func (g Glass) checkFunctionality() string {
	if g.functional {
		return "the glass is functional and in use"
	} else {
		return "the glass is broken or not functional"
	}
}

func (g Glass) reflectLight(level int) {
	if level > 80 {
		fmt.Println("the glass reflects")
	} else if level > 30 {
		fmt.Println("the glass reflects  normal ")
	} else {
		fmt.Println("the glass no reflects")
	}
}
func (g Glass) testResistance(force int) string {
	if force > 50 {
		return "the glas was damaged for force "
	} else {
		return "the glass resisted"
	}
}
