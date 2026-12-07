function queueReactNativeMicrotask(arg0) {
  closure_129_0 = arg0;
  closure_129_1 = HermesBuiltin.apply(1);
  const tmp2 = +closure_1_13;
  closure_1_13 = tmp2 + 1;
  let length = closure_1_9.pop();
  if (length >= undefined) {
    length = closure_1_8.length;
  }
  closure_1_8[length] = tmp2;
  closure_1_6[length] = function() { /* body not rendered: F7865 */ };
  closure_1_7[length] = "queueReactNativeMicrotask";
  closure_1_10.push(tmp2);
  return tmp2;
}
