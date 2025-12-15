<script setup>
import { ref, computed } from 'vue'

const valueLeft = ref(1)
const unitLeft = ref('kg')
const unitRight = ref('g')

const factor = {
  kg: 1000,
  g: 1,
  mg: 0.001
}

const result = computed(() => {
  return (valueLeft.value * factor[unitLeft.value]) / factor[unitRight.value]
})
</script>

<template>
  <div>
    <h2>Konverter Berat</h2>
    <p><b>1 kilogram = 1000 gram</b></p>

    <div class="row">
      <div>
        <input type="number" v-model="valueLeft" />
        <select v-model="unitLeft">
          <option value="kg">kilogram (kg)</option>
          <option value="g">gram (g)</option>
          <option value="mg">miligram (mg)</option>
        </select>
      </div>

      <span>⇄</span>

      <div>
        <input type="number" :value="result" readonly />
        <select v-model="unitRight">
          <option value="kg">kilogram (kg)</option>
          <option value="g">gram (g)</option>
          <option value="mg">miligram (mg)</option>
        </select>
      </div>
    </div>
  </div>
</template>

<style>
.row {
  display: flex;
  align-items: center;
  gap: 15px;
}
input, select {
  padding: 8px;
  width: 180px;
}
</style>
