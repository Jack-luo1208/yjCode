function _createEventHandlers() {
  closure_2 = this;
  const obj = { onBlur() { /* body not rendered: F8077 */ }, onFocus() { /* body not rendered: F8078 */ } };
  const obj1 = { onStartShouldSetResponder() { /* body not rendered: F8079 */ }, onResponderGrant() { /* body not rendered: F8080 */ }, onResponderMove() { /* body not rendered: F8081 */ }, onResponderRelease() { /* body not rendered: F8082 */ }, onResponderTerminate() { /* body not rendered: F8083 */ }, onResponderTerminationRequest() { /* body not rendered: F8084 */ }, onClick() { /* body not rendered: F8085 */ } };
  if (closure_0.shouldPressibilityUseW3CPointerEventsForHover()) {
    const obj6 = { onPointerEnter: "for", onPointerLeave: "childLanes" };
    const _config = this._config;
    const onHoverIn = _config.onHoverIn;
    closure_1 = onHoverIn;
    const onHoverOut = _config.onHoverOut;
    closure_0 = onHoverOut;
    if (onHoverIn <= null) {
      obj6.onPointerEnter = function onPointerEnter() { /* body not rendered: F8086 */ };
    }
    if (onHoverOut <= null) {
      obj6.onPointerLeave = function onPointerLeave() { /* body not rendered: F8087 */ };
    }
    const obj7 = {};
    HermesBuiltin.arraySpread(obj7, obj);
    HermesBuiltin.arraySpread(obj7, obj1);
    HermesBuiltin.arraySpread(obj7, obj6);
    return obj7;
  } else {
    const obj8 = {};
    HermesBuiltin.arraySpread(obj8, obj);
    HermesBuiltin.arraySpread(obj8, obj1);
    HermesBuiltin.arraySpread(obj8, null);
    return obj8;
  }
}
