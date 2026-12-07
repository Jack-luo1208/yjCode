function flattenChild(arg0) {
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  closure_0 = undefined;
  closure_1 = undefined;
  const tmp2 = closure_1_2;
  if (closure_2_8.isScreen(arg0, closure_1_2)) {
    closure_1.push(arg0.props);
    if (flag) {
      const result = closure_2.set(arg0.props.name, arg2);
    }
  } else {
    const obj = closure_2_5;
    if (closure_2_5.isNativeTabTrigger(arg0, tmp2)) {
      const result1 = obj.convertTabPropsToOptions(arg0.props);
      const obj1 = {};
      const push = closure_1.push;
      HermesBuiltin.arraySpread(obj1, arg0.props);
      let tmp17 = result1;
      if (flag) {
        const obj4 = {};
        HermesBuiltin.arraySpread(obj4, result1);
        obj4.hidden = true;
        tmp17 = obj4;
      }
      obj1.options = tmp17;
      push(obj1);
      if (flag) {
        const result2 = closure_2.set(arg0.props.name, arg2);
      }
    } else if (closure_2_7.isProtectedReactElement(arg0)) {
      const guard = arg0.props.guard;
      closure_0 = flag || !guard;
      let redirectTo = arg2;
      if (!guard) {
        redirectTo = arg0.props.redirectTo;
      }
      closure_1 = redirectTo;
      const Children = closure_2_3().Children;
      const item = Children.forEach(arg0.props.children, function() { /* body not rendered: F11152 */ });
    } else {
      const tmp4 = closure_1_1;
      if (tmp4) {
        closure_0.push(arg0);
        return null;
      } else {
        const _console = console;
        const _HermesInternal = HermesInternal;
        console.warn("Layout children must be of type Screen, all other children are ignored. To use custom children, create a custom <Layout />. Update Layout Route at: \"app" + tmp2 + "/_layout\"");
        return null;
      }
    }
  }
}
