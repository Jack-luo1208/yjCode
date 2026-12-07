function setIsStrictModeForDevtools(arg0) {
  if (typeof closure_1_89 === "function") {
    closure_1_90(arg0);
  }
  const obj = closure_1_92;
  if (obj) {
    if (typeof obj.setStrictMode === "function") {
      obj.setStrictMode(closure_1_91, arg0);
    }
  }
}
