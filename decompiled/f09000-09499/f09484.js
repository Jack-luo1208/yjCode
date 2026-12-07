function f9484(arg0, arg1) {
  const obj = closure_2_4;
  const tmp2 = closure_2_8;
  if (closure_2_4.isChildOfType(arg0, closure_2_8.StackScreen)) {
    let fn;
    const props2 = arg0.props;
    const children = props2.children;
    closure_130_0 = children;
    let options = props2.options;
    closure_130_1 = options;
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, props2, Object.assign({ children: 0, options: 0 }));
    if (typeof options === "function") {
      fn = function() { /* body not rendered: F10798 */ };
    } else {
      const appendScreenStackPropsToOptions = tmp2.appendScreenStackPropsToOptions;
      if (options > null) {
        options = {};
      }
      const obj8 = { children: null };
      obj8.children = children;
      fn = appendScreenStackPropsToOptions(options, obj8);
    }
    const obj9 = {};
    const jsx2 = closure_2_2().jsx;
    const Screen = closure_2_6.Screen;
    HermesBuiltin.arraySpread(obj9, arraySpreadResult);
    obj9.options = fn;
    return jsx2(Screen, obj9, arraySpreadResult.name);
  } else {
    const tmp3 = closure_2_5;
    if (obj.isChildOfType(arg0, closure_2_5.Protected)) {
      const obj10 = {};
      const props = arg0.props;
      closure_129_0 = props;
      const obj11 = {};
      const jsx = closure_2_2().jsx;
      const Protected = tmp3.Protected;
      HermesBuiltin.arraySpread(obj11, props);
      const Children = closure_2_3().Children;
      const toArrayResult = Children.toArray(props.children);
      const mapped = toArrayResult.map(() => { /* body not rendered: F9484 */ });
      const _Boolean = Boolean;
      obj11.children = mapped.filter(Boolean);
      HermesBuiltin.arraySpread(obj10, obj11);
      const _HermesInternal3 = HermesInternal;
      return jsx(Protected, obj10, "" + arg1 + "-" + closure_1_0.guard);
    } else if (obj.isChildOfType(arg0, closure_2_7.StackHeaderComponent)) {
      return null;
    } else {
      const _console = console;
      const _default = closure_2_3().default;
      if (_default.isValidElement(arg0)) {
        const _HermesInternal2 = HermesInternal;
        warn("Unknown child element passed to Stack: " + arg0.type);
      } else {
        const _HermesInternal = HermesInternal;
        warn("Unknown child element passed to Stack: " + arg0);
      }
      return null;
    }
  }
}
