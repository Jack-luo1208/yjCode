function getLayoutNode(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  const str = arg0.route;
  obj.route = str.replace(/\/?_layout$/, "");
  obj.children = [];
  obj.groupName = closure_1_0.matchLastGroupName(arg0.route);
  return obj;
}
