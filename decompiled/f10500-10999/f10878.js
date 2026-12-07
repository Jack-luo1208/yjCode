function onNativeDismissPrevented() {
  let tmp3;
  const tmp = closure_1_1;
  if (tmp) {
    closure_2_1(1, closure_1_0.key);
    tmp3 = closure_1_0;
  } else {
    const _console = console;
    tmp3 = closure_1_0;
    const _HermesInternal = HermesInternal;
    console.warn("ExperimentalStack received `onNativeDismissPrevented` for route '" + closure_1_0.name + "' without an active removal guard. The dismiss action was ignored because prevention context and native state are out of sync.");
  }
  const obj = { type: "gestureCancel", data: "type", target: "text/event-stream, application/x-ndjson, application/json" };
  obj.target = tmp3.key;
  closure_2_0(obj);
}
