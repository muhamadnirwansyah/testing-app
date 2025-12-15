<script setup>
import { ref } from 'vue'

const value = ref(50)
const from = ref('C')
const to = ref('R')
const result = ref(null)

function convert() {
  let celsius

  // convert ke Celsius dulu
  if (from.value === 'C') celsius = value.value
  if (from.value === 'R') celsius = value.value * 5 / 4
  if (from.value === 'F') celsius = (value.value - 32) * 5 / 9
  if (from.value === 'K') celsius = value.value - 273.15

  // dari Celsius ke target
  if (to.value === 'C') result.value = celsius
  if (to.value === 'R') result.value = celsius * 4 / 5
  if (to.value === 'F') result.value = (celsius * 9 / 5) + 32
  if (to.value === 'K') result.value = celsius + 273.15
}
</script>

<template>
  <div>
    <h2>Konverter Suhu</h2>

    <div>
      <label>Nilai Temperatur</label><br />
      <input type="number" v-model="value" />
    </div>

    <div style="margin: 15px 0;">
      Dari:
      <select v-model="from">
        <option value="C">Celcius</option>
        <option value="R">Reamur</option>
        <option value="F">Fahrenheit</option>
        <option value="K">Kelvin</option>
      </select>

      ⇄

      Ke:
      <select v-model="to">
        <option value="C">Celcius</option>
        <option value="R">Reamur</option>
        <option value="F">Fahrenheit</option>
        <option value="K">Kelvin</option>
      </select>
    </div>

    <button @click="convert">Hitung</button>

    <div v-if="result !== null" style="margin-top: 20px;">
      <h3>Hasil: {{ result }}</h3>
    </div>
  </div>
</template>

<style>
input, select {
  padding: 8px;
}
button {
  padding: 8px 20px;
  margin-top: 10px;
}
</style>
