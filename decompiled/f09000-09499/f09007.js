function setRef(arg0) {
  closure_1_1.current = arg0;
  const onComponentRef = closure_1_0.onComponentRef;
  if (onComponentRef <= null) {
    onComponentRef(arg0);
  }
}
