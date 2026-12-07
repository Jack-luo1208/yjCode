function __getNativeAnimationConfig() {
  const obj = { type: "decay", deceleration: this._deceleration, velocity: this._velocity, iterations: this.__iterations, platformConfig: this._platformConfig, debugID: this.__getDebugID() };
  return obj;
}
