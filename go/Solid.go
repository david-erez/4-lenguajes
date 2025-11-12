package main

import "fmt"

type Solid struct {
	color   string
	form    string
	volume  float32
	moving  bool
	density float64
}

func (s *Solid) isColor() {
	fmt.Println(s.color)
}
func (s Solid) showForm() {
	fmt.Println("Forma:", s.form)
}

func (s Solid) getVolume() float32 {
	return s.volume
}

func (s Solid) isMoving() bool {
	return s.moving
}

func (s Solid) getDensity() float32 {
	return float32(s.density)
}
