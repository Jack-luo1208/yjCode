function Screen(arg0) {
  const options = arg0.options;
  closure_129_0 = options;
  closure_129_1 = undefined;
  if (arg0.name) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The name prop on the Screen component may only be used when it is inside a Layout route");
    throw error;
  } else {
    const navigation = closure_1_3.useNavigation();
    closure_129_1 = navigation;
    const items = [, ];
    items[0] = navigation;
    items[1] = options;
    const safeLayoutEffect = closure_1_4.useSafeLayoutEffect(() => { /* body not rendered: F9385 */ }, items);
    return null;
  }
}
