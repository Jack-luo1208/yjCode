function Suspender(arg0) {
  let children;
  try {
    children = arg0.children;
    if (arg0.freeze) {
      throw closure_1_2;
    }
  } catch (e) {
    const obj = { children: null };
    obj.children = children;
    return closure_1_1.jsx(closure_1_0.Fragment, obj);
  }
}
