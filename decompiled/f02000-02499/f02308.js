function createViewTransitionInstance(arg0) {
  closure_1_432 = closure_1_432 + 2;
  closure_1_411(arg0, closure_1_432);
  const obj = { name: arg0, old: null, new: null };
  const obj1 = Object.create(closure_1_414.prototype);
  obj1._pseudo = "old";
  obj1._name = arg0;
  obj.old = obj1;
  const obj2 = Object.create(closure_1_414.prototype);
  obj2._pseudo = "new";
  obj2._name = arg0;
  obj.new = obj2;
  return obj;
}
