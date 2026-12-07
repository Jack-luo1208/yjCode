function registerObserver(arg0, arg1) {
  closure_1_4 = closure_1_4 + 1;
  const obj = { observer: arg0, callback: arg1 };
  const result = closure_1_6.set(closure_1_4, obj);
  return closure_1_4;
}
