function f9289(arg0) {
  const obj = { error: null };
  const settle = closure_1_3.settle;
  const obj1 = { cause: arg0 };
  const error = new Error("Failed to load loader data for route: " + closure_1_1, obj1);
  obj.error = error;
  return settle(closure_1_1, closure_1_2, closure_1_0, obj);
}
