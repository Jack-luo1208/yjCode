function convertComponentSrcToImageSource(arg0) {
  let obj4;
  const obj = closure_1_3;
  const tmp = closure_1_4;
  if (closure_1_3.isChildOfType(arg0, closure_1_4.NativeTabsTriggerVectorIcon)) {
    const props2 = arg0.props;
    const obj1 = { src: null };
    const family = props2.family;
    obj1.src = family.getImageSource(props2.name, 24, "white");
    obj4 = obj1;
  } else if (obj.isChildOfType(arg0, tmp.NativeTabsTriggerPromiseIcon)) {
    obj4 = { src: null };
    const props = arg0.props;
    obj4.src = props.loader();
  } else {
    const _console = console;
    console.warn("Only VectorIcon is supported as a React element in Icon.src");
  }
  return obj4;
}
