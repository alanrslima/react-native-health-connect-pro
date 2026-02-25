import { TurboModuleRegistry, type TurboModule } from 'react-native';

export interface Spec extends TurboModule {
  multiply(a: number, b: number): number;
  getAvailability(): Promise<string>;
}

export default TurboModuleRegistry.getEnforcing<Spec>('HealthConnectPro');
