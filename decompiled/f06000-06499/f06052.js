function useInvalidPreventRemoveError(arg0, arg1) {
  closure_129_0 = arg1;
  const values = Object.values(arg0);
  const found = values.find(function() { /* body not rendered: F9178 */ });
  closure_129_1 = found;
  let prop;
  if (found != null) {
    const options = found.options;
    if (options != null) {
      prop = options.headerBackButtonMenuEnabled;
    }
  }
  closure_129_2 = prop;
  let name;
  if (found != null) {
    const route = found.route;
    if (route != null) {
      name = route.name;
    }
  }
  closure_129_3 = name;
  const items = [, , ];
  items[0] = found;
  items[1] = prop;
  items[2] = name;
  const obj = closure_1_2();
  const effect = obj.useEffect(() => { /* body not rendered: F9179 */ }, items);
}
