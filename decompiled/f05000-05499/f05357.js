function throwBeforeFirstRender() {
  const error = new Error("The imperative router is unavailable before the first render has finished.");
  throw error;
}
