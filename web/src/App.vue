<script setup>
import { ref } from 'vue'
import KonverterBerat from './components/KonverterBerat.vue'
import KonverterSuhu from './components/KonverterSuhu.vue'

const activeMenu = ref('berat')
</script>

<template>
  <div class="container">
    <div class="nav">
      <button
        :class="{ active: activeMenu === 'berat' }"
        @click="activeMenu = 'berat'"
      >
        Konverter Berat
      </button>

      <button
        :class="{ active: activeMenu === 'suhu' }"
        @click="activeMenu = 'suhu'"
      >
        Konverter Suhu
      </button>
    </div>

    <KonverterBerat v-if="activeMenu === 'berat'" />
    <KonverterSuhu v-if="activeMenu === 'suhu'" />
  </div>
</template>

<style>
.container {
  width: 900px;
  margin: auto;
}

.nav {
  margin-bottom: 30px;
}

button {
  padding: 10px 20px;
  margin-right: 10px;
  border-radius: 20px;
  border: 1px solid #aaa;
  cursor: pointer;
}

button.active {
  background: #4caf50;
  color: white;
}
</style>
