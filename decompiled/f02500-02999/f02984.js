function registerObserver(arg0, arg1) {
  closure_1_5 = closure_1_5 + 1;
  const obj = { observer: arg0, callback: arg1 };
  const result = closure_1_7.set(closure_1_5, obj);
  return closure_1_5;
}
