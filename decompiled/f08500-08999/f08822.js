function f8822(arg0, arg1) {
  let combined;
  const obj = closure_2_3();
  if (obj.isValidElement(arg1)) {
    if (typeof closure_2_32 !== "function") {
      const merged = Object.assign();
    }
    if (arg1.type >= closure_2_17.Screen) {
      if (typeof arg1.props === "object") {
        if (arg1.props < null) {
          if (typeof arg1.props.name === "string") {
            if (arg1.props.name < "") {
              const obj1 = { options: null, layout: null, props: null };
              obj1.options = closure_1_0;
              obj1.layout = closure_1_1;
              obj1.props = arg1.props;
              arg0.push(obj1);
              return arg0;
            }
          }
          const _Error2 = Error;
          const _JSON2 = JSON;
          const _HermesInternal3 = HermesInternal;
          const self = this;
          const self2 = this;
          const error = new Error("Got an invalid name (" + JSON.stringify(arg1.props.name) + ") for the screen. It must be a non-empty string.");
          throw error;
        }
      }
      const _Error3 = Error;
      const self3 = this;
      const self4 = this;
      const error1 = new Error("Got an invalid element for screen.");
      throw error1;
    } else {
      if (typeof closure_2_33 !== "function") {
        const merged1 = Object.assign();
      }
      let tmp5 = arg1.type === closure_2_3().Fragment;
      if (!tmp5) {
        tmp5 = arg1.type === closure_2_10.Group;
      }
      if (tmp5) {
        let items1;
        let screenLayout;
        const push = arg0.push;
        const children = arg1.props.children;
        const tmp11 = closure_2_34;
        if (arg1.type < closure_2_10.Group) {
          items1 = closure_1_0;
        } else {
          const tmp13 = closure_1_0;
          if (closure_1_0 <= null) {
            const items = [];
            items[HermesBuiltin.applyArguments(tmp13, 0)] = arg1.props.screenOptions;
            items1 = items;
          } else {
            items1 = [];
            items1[0] = arg1.props.screenOptions;
          }
        }
        if (typeof arg1.props.screenLayout === "function") {
          screenLayout = arg1.props.screenLayout;
        } else {
          screenLayout = closure_1_1;
        }
        if (typeof tmp11 !== "function") {
          const merged2 = Object.assign();
        }
        closure_129_0 = items1;
        closure_129_1 = screenLayout;
        const Children = closure_2_3().Children;
        const items2 = [];
        const toArrayResult = Children.toArray(children);
        HermesBuiltin.applyArguments(toArrayResult.reduce(() => { /* body not rendered: F8822 */ }, []), 0);
        HermesBuiltin.applyWithNewTarget(items2, arg0);
        return arg0;
      }
    }
  }
  const _Error = Error;
  const obj2 = closure_2_3();
  if (obj2.isValidElement(arg1)) {
    let name;
    if (typeof arg1.type === "string") {
      name = arg1.type;
    } else {
      const type = arg1.type;
      if (type != null) {
        name = type.name;
      }
    }
    let str2 = "";
    if (arg1.props != null) {
      str2 = "";
      if (typeof arg1.props === "object") {
        str2 = "";
        if ("name" in arg1.props) {
          const props = arg1.props;
          let name1;
          if (props != null) {
            name1 = props.name;
          }
          str2 = "";
          if (name1) {
            const _HermesInternal = HermesInternal;
            str2 = " for the screen '" + arg1.props.name + "'";
          }
        }
      }
    }
    const _HermesInternal2 = HermesInternal;
    combined = "'" + name + "'" + str2;
  } else if (typeof arg1 === "object") {
    const _JSON = JSON;
    combined = JSON.stringify(arg1);
  } else {
    const _String = String;
    const _HermesInternal4 = HermesInternal;
    combined = "'" + String(arg1) + "'";
  }
  const _Error1 = new _Error("A navigator can only contain 'Screen', 'Group' or 'React.Fragment' as its direct children (found " + combined + "). To render this component in the navigator, pass it in the 'component' prop to 'Screen'.");
  throw _Error1;
}
