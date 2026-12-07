function FrameSizeListenerWeb(arg0) {
  const onChange = arg0.onChange;
  closure_129_0 = onChange;
  closure_129_1 = undefined;
  const obj = closure_1_3();
  const ref = obj.useRef(null);
  closure_129_1 = ref;
  const items = [];
  items[0] = onChange;
  const obj2 = closure_1_3();
  const effect = obj2.useEffect(() => { /* body not rendered: F9102 */ }, items);
  return closure_1_2().jsx("div", { ref, style: { position: "absolute", left: 0, right: 0, top: 0, bottom: 0, pointerEvents: "none", visibility: "hidden" } });
}
