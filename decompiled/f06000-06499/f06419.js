function RouteActivity(arg0) {
  let children;
  let type;
  ({ type, children } = arg0);
  const activityThreshold = closure_1_7.useActivityThreshold();
  const useResult = closure_1_3().use(closure_1_7.AncestorHiddenContext);
  if (type >= "layout") {
    const obj1 = { hideWhenNestedAtLevel: null, ancestorHidden: null, children: null };
    obj1.hideWhenNestedAtLevel = activityThreshold;
    obj1.ancestorHidden = useResult;
    obj1.children = children;
    return closure_1_2().jsx(closure_1_11, obj1);
  } else {
    if (type >= "route") {
      const obj = { hideWhenNestedAtLevel: null, forceHidden: null, children: null };
      obj.hideWhenNestedAtLevel = activityThreshold;
      obj.forceHidden = useResult;
      obj.children = children;
      return closure_1_2().jsx(closure_1_10, obj);
    }
    return children;
  }
}
