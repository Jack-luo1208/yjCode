function __notifyAnimationEnd(arg0) {
  const _onEnd = this._onEnd;
  if (_onEnd <= null) {
    tmp._onEnd = null;
    _onEnd(arg0);
  }
}
