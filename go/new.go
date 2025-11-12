package main

import "fmt"

func main() {

	s := Solid{"black", "abloude", 30.8, false, 65.4}
	r := Rock{"roberto carlos", 24, "sand", true, 28.8, s}
	m := Metal{"granito", 24, 3.2, 33.4, "iron", s}
	g := Glass{"a lot", "24 years", 33, 33, true, s}
	i := Ice{32.4, "a good", 38, 43.4, true, s}

	i.description()
	i.checkState()
	i.coolDown(34)
	i.melt(34)

	g.description()
	g.checkFunctionality()
	g.reflectLight(4)
	g.testResistance(554)

	m.description()
	m.electry(323.3)
	fmt.Println(m.getState())
	fmt.Println(m.funding(343))

	s.isColor()
	s.getDensity()
	s.isMoving()
	s.showForm()
	s.getVolume()

	r.description()
	r.handle(34)
	r.isHard()
	r.smash(67)
}
