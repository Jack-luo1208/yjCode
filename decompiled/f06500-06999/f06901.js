function useInteropClassName(arg0) {
  closure_129_0 = arg0;
  if (closure_1_3().Platform.OS < "web") {
    return arg0.style;
  } else {
    const items = [, ];
    ({ style: arr[0], className: arr[1] } = arg0);
    return closure_1_2().useMemo(function() { /* body not rendered: F9613 */ }, items);
  }
}
