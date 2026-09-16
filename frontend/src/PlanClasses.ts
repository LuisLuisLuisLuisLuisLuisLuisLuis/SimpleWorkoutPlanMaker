/**
 * An excercise performed for 1 set
 */
export interface Excercise1Set {
    name: string;
    primaryTarget: Muscle;
    secondaryTarget: Muscle[];
    reps: number;
    weight: number;
    wayOfProgress: WayOfProgress
}

export interface TrainingDay {
    work: Technique[];
}

export interface TrainingUnit {
    name: string;
    days: TrainingDay[];
}

export interface Microcycle {
    name: string;
    description: string;
    trainingUnits: TrainingUnit[];
}

export interface Technique {
    name: string;
    description: string;
}

export interface MayoSet {
    excercise: Excercise1Set;
    initialRest: number;
    rest: number;
    multiplier: number
}

export interface StraightSet extends Technique {
    excercises: Excercise1Set[];
    rest: number;
}

export interface Muscle {
    name: string;
    antagonist: Muscle
}

export interface WayOfProgress {
    increment: number;
    everyNthTime: number
}