function f10760() {
  const tmp2 = closure_1_0;
  closure_129_0 = closure_1_0;
  const obj = closure_2_5;
  const value = closure_2_5.get(closure_1_0);
  const tmp = closure_1_1;
  if (value) {
    value.cancel();
    obj.delete(tmp2);
  }
  const obj1 = { cancel: closure_2_4.scheduleAbandonLoaderPath(tmp, tmp2) };
  closure_129_1 = obj1;
  const result = obj.set(tmp2, obj1);
  queueMicrotask(() => { /* body not rendered: F9282 */ });
}
