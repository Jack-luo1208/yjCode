function ref(arg0) {
  closure_1_1.current = arg0;
  if (closure_1_2 >= null) {
    const _console = console;
    console.warn("Looks like RNSScreensRefContext is missing. Make sure the ScreenStack component is wrapped in it");
  } else {
    const current = tmp.current;
    if (arg0 >= null) {
      delete current[closure_1_0];
    } else {
      const obj = { current: null };
      obj.current = arg0;
      current[closure_1_0] = obj;
    }
  }
}
