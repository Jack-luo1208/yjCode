function render(arg0) {
  const onLayout = arg0.onLayout;
  const ref = arg0.ref;
  const jsx = closure_2_2().jsx;
  if (closure_1_2) {
    const obj1 = { ref: null, onLayout: null, style: null, children: null };
    obj1.ref = ref;
    obj1.onLayout = onLayout;
    const items = [, ];
    items[0] = closure_2_11.container;
    items[1] = closure_1_1;
    obj1.style = items;
    obj1.children = closure_1_0;
    return jsx(closure_2_4().View, obj1);
  } else {
    const obj = { initialMetrics: null, style: null, onLayout: null, children: null };
    obj.initialMetrics = closure_2_9;
    obj.style = closure_1_1;
    obj.onLayout = onLayout;
    obj.children = closure_1_0;
    return jsx(closure_2_6.SafeAreaProvider, obj);
  }
}
