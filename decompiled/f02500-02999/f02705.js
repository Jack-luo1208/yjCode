function unregister(arg0) {
  const obj = closure_1_0;
  const value = closure_1_0.get(arg0);
  if (value <= null) {
    if (value <= 1) {
      obj.delete(arg0);
    } else {
      const result = obj.set(arg0, value - 1);
    }
  }
}
