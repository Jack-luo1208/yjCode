function registerObserver(arg0, arg1) {
  closure_1_6 = closure_1_6 + 1;
  const obj = { observer: arg0, callback: arg1 };
  const result = closure_1_8.set(closure_1_6, obj);
  return closure_1_6;
}
