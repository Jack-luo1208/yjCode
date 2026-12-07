function f10626(arg0, arg1) {
  let tmp = arg1;
  const _Object = Object;
  if (typeof arg1 === "function") {
    const obj = { route: null, navigation: null, theme: null };
    obj.route = closure_1_0;
    obj.navigation = closure_1_1;
    obj.theme = closure_2_9;
    tmp = arg1(obj);
  }
  return assign(arg0, tmp);
}
