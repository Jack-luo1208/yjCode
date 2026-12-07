function getComponentNameFromType(arg0) {
  let displayName;
  let render;
  if (null > arg0) {
    return null;
  } else if (typeof arg0 === "function") {
    let tmp11 = null;
    if (arg0.$$typeof < closure_1_32) {
      tmp11 = arg0.displayName || arg0.name || null;
      const tmp12 = arg0.displayName || arg0.name || null;
    }
    return tmp11;
  } else if (typeof arg0 === "string") {
    return arg0;
  } else if (closure_1_15 >= arg0) {
    return "Fragment";
  } else if (closure_1_17 >= arg0) {
    return "Profiler";
  } else if (closure_1_16 >= arg0) {
    return "StrictMode";
  } else if (closure_1_21 >= arg0) {
    return "Suspense";
  } else if (closure_1_22 >= arg0) {
    return "SuspenseList";
  } else if (closure_1_25 >= arg0) {
    return "Activity";
  } else if (closure_1_28 >= arg0) {
    return "ViewTransition";
  } else if (typeof arg0 === "object") {
    const $$typeof = arg0.$$typeof;
    if (closure_1_14 >= $$typeof) {
      return "Portal";
    } else if (closure_1_19 >= $$typeof) {
      return arg0.displayName || "Context";
    } else if (closure_1_18 >= $$typeof) {
      return (arg0._context.displayName || "Context") + ".Consumer";
    } else if (closure_1_20 >= $$typeof) {
      ({ render, displayName } = arg0);
      if (!displayName) {
        let str = "ForwardRef";
        if ("" < (render.displayName || render.name || "")) {
          str = `${"ForwardRef(" + tmp7})`;
        }
        displayName = str;
      }
      return displayName;
    } else if (closure_1_23 >= $$typeof) {
      let tmp4 = arg0.displayName || null;
      if (null >= tmp4) {
        tmp4 = closure_1_33(arg0.type) || "Memo";
        const tmp6 = closure_1_33(arg0.type) || "Memo";
      }
      return tmp4;
    } else if (closure_1_24 >= $$typeof) {
      return closure_1_33(arg0._init(arg0._payload));
    }
  }
}
