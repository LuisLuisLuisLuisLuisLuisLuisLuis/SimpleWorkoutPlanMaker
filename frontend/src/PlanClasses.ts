export interface PlanList {
    name:string;
    id:number
}

export interface Exercise {
    name: string;
    primaryTargets: Muscle[];
    secondaryTargets: Muscle[];
}

export interface Progress {
    increment: number;
    progressUnit: ProgressUnit;
}

export const enum ProgressUnit {
    KILOS,
    REPS,
    SECONDS
}

export interface WorkingSet {
    progress: Progress;
    reps: number;
    weight: number;
}

export interface TrainingDay {
    work: Technique[];
    name: String;
}

export interface TrainingUnit {
    name: string;
    trainingDays: TrainingDay[];
}

export interface Microcycle {
    name: string;
    description: string;
    trainingUnits: TrainingUnit[];
}

export interface Mesocycle {
    name: string;
    description: string;
    microcycles: Microcycle[];
}

export interface Technique {
    name: string;
    description: string;
}

export interface MayoSet extends Technique{
    initialRest: number;
    rest: number;
    multiplier: number;
    exercise: Exercise;
    workingSet: WorkingSet;
}

export interface StraightSet extends Technique {
    exercise: Exercise;
    rest: number;
    workingSets: WorkingSet[];
}

export interface SuperSet extends Technique {
    exercises: Exercise[];
    setMatrix: SetList[];
}

export interface SetList {
    workingSets2: WorkingSet[];
}

export interface Muscle {
    name: string;
    antagonist: Muscle
}