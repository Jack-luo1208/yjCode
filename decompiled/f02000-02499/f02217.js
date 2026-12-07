function safelyCallComponentWillUnmount(arg0, arg1, arg2) {
  arg2.props = closure_1_246(arg0.type, arg0.memoizedProps);
  arg2.state = arg0.memoizedState;
  arg2.componentWillUnmount();
}
