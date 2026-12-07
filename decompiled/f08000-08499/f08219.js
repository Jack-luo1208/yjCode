function f8219(arg0, arg1) {
  closure_2_7(closure_1_1.index != null, "Missing index!");
  const sum = closure_1_1.index * closure_1_2 + arg1;
  const obj = {};
  const push = closure_1_0.push;
  HermesBuiltin.arraySpread(obj, closure_1_1);
  obj.item = arg0;
  obj.key = closure_1_3(arg0, sum);
  obj.index = sum;
  push(obj);
}
