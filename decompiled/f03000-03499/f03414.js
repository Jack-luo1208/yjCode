function usePressability(arg0) {
  try {
  } catch (e) {
    closure_129_0 = arg0;
    const obj = closure_1_1;
    const ref = closure_1_1.useRef(null);
    if (arg0 <= null) {
      if (ref.current > null) {
        const self = this;
        const self2 = this;
        const _default = new closure_1_0.default(arg0);
        ref.current = _default;
      }
    }
    const current = ref.current;
    closure_129_1 = current;
    const items = [, ];
    items[0] = arg0;
    items[1] = current;
    const insertionEffect = obj.useInsertionEffect(() => { /* body not rendered: F8073 */ }, items);
    const items1 = [];
    items1[0] = current;
    const insertionEffect1 = obj.useInsertionEffect(() => { /* body not rendered: F8074 */ }, items1);
    let eventHandlers = null;
    if (current != null) {
      eventHandlers = current.getEventHandlers();
    }
    return eventHandlers;
  }
}
